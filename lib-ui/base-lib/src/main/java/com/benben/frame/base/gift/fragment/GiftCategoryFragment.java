package com.benben.frame.base.gift.fragment;

import static com.benben.frame.base.app.BaseRequestApi.URL_ROOM_GIFT_LIST;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.gift.GiftCategory;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.network.noHttp.core.NoHttpRequestImpl;
import com.benben.widget.R;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 礼物-分类
 */
public class GiftCategoryFragment extends Fragment {

    private GiftCategory data;
    private int pages;
    private ViewPager viewPager;
    private String directId;
    private String categoryId;
    private InnerPagerAdapter innerPagerAdapter;

    public static GiftCategoryFragment newInstance(GiftCategory giftCategory) {
        Bundle args = new Bundle();
        GiftCategoryFragment fragment = new GiftCategoryFragment();
        args.putParcelable("data", giftCategory);
        fragment.setArguments(args);
        return fragment;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gift_category, container, false);
        viewPager = view.findViewById(R.id.viewPager);
        data = getArguments().getParcelable("data");
        if (data != null) {
            directId = data.getDirectId();
            categoryId = data.getCategoryId();
        }
        initAdapter();
        getData();
        return view;
    }


    private void initAdapter() {
        pages = ObjectUtils.isEmpty(data.getGifts()) ? 0 : data.getGifts().size();
        innerPagerAdapter = new InnerPagerAdapter(getChildFragmentManager(), new ArrayList<>());
        viewPager.setAdapter(innerPagerAdapter);
        viewPager.setOffscreenPageLimit(pages == 0 ? 1 : pages - 1);
        viewPager.setOnTouchListener(new View.OnTouchListener() {
            private float startX;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = event.getX();
                        // 禁止外层拦截
                        v.getParent().requestDisallowInterceptTouchEvent(true);
                        break;

                    case MotionEvent.ACTION_MOVE:
                        float dx = event.getX() - startX;
                        int currentItem = viewPager.getCurrentItem();

                        // 左边界右滑
                        if (currentItem == 0 && dx > 0) {
                            v.getParent().requestDisallowInterceptTouchEvent(false);
                        }
                        // 右边界左滑
                        else if (currentItem == pages - 1 && dx < 0) {
                            v.getParent().requestDisallowInterceptTouchEvent(false);
                        } else {
                            v.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        break;
                }
                return false;
            }
        });

    }

    private void getData() {
        if (pages == 0) {
            getGiftList();
        } else {
            List<List<GiftCategory.GiftItem>> toPages = splitToPages(data.getGifts(), 8);
            innerPagerAdapter.setData(toPages);
            viewPager.setOffscreenPageLimit(toPages.size() - 1);
        }
    }

    private List<List<GiftCategory.GiftItem>> splitToPages(List<GiftCategory.GiftItem> gifts, int pageSize) {
        List<List<GiftCategory.GiftItem>> pages = new ArrayList<>();
        for (int i = 0; i < gifts.size(); i += pageSize) {
            int end = Math.min(i + pageSize, gifts.size());
            pages.add(gifts.subList(i, end));
        }
        return pages;
    }

    public void getGiftList() {
        String url;
        if (ObjectUtils.isEmpty(directId)) {
            if ("2".equals(categoryId)) {
                url = BaseRequestApi.URL_LUCKY_BOX_LIST;
            } else {
                url = URL_ROOM_GIFT_LIST;
            }
        } else {
            if ("2".equals(categoryId)) {
                url = BaseRequestApi.URL_LUCKY_BOX_LIST;
            } else {
                url = BaseRequestApi.URL_GIFT_LIST;
            }
        }
        NoHttpRequestImpl build = ProRequest.get(ActivityUtils.getTopActivity()).setUrl(url)
                .addParam("directSeedingId", directId)
                .addParam("giftType", categoryId)
                .setLoading(false)
                .build();
        if (ObjectUtils.isEmpty(directId)) {
            if ("2".equals(categoryId)) {
                build.postAsync(true, new ICallback<ListBean<GiftCategory.GiftItem>>(false) {

                    @Override
                    public void onSuccess(ListBean<GiftCategory.GiftItem> response) {
                        List<GiftCategory.GiftItem> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        for (GiftCategory.GiftItem row : rows) {
                            row.setGiftType(categoryId);
                            row.setIsBb(1);
                        }
                        pages = rows.size();
                        data.setGifts(rows);
                        List<List<GiftCategory.GiftItem>> lists = splitToPages(rows, 8);
                        viewPager.setOffscreenPageLimit(pages == 0 ? 1 : pages - 1);
                        innerPagerAdapter.setData(lists);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
            } else {
                build.getAsync(true, new ICallback<ListBean<GiftCategory.GiftItem>>(false) {
                    @Override
                    public void onSuccess(ListBean<GiftCategory.GiftItem> response) {
                        List<GiftCategory.GiftItem> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        pages = rows.size();
                        data.setGifts(rows);
                        List<List<GiftCategory.GiftItem>> lists = splitToPages(rows, 8);
                        viewPager.setOffscreenPageLimit(pages == 0 ? 1 : pages - 1);
                        innerPagerAdapter.setData(lists);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
            }
        } else {
            build.postAsync(true, new ICallback<ListBean<GiftCategory.GiftItem>>(false) {

                @Override
                public void onSuccess(ListBean<GiftCategory.GiftItem> response) {
                    List<GiftCategory.GiftItem> rows = response.getRows();
                    if (rows == null) {
                        rows = new ArrayList<>();
                    }
                    for (GiftCategory.GiftItem row : rows) {
                        row.setGiftType(categoryId);
                        row.setIsBb("2".equals(categoryId) ? 1 : 0);
                    }
                    pages = rows.size();
                    data.setGifts(rows);
                    List<List<GiftCategory.GiftItem>> lists = splitToPages(rows, 8);
                    viewPager.setOffscreenPageLimit(pages == 0 ? 1 : pages - 1);
                    innerPagerAdapter.setData(lists);
                }

                @Override
                public void onFail(String errorCode, String errorMsg) {

                }

            });
        }
    }

    public class InnerPagerAdapter extends FragmentStatePagerAdapter {
        private List<List<GiftCategory.GiftItem>> pages;

        public InnerPagerAdapter(FragmentManager fm, List<List<GiftCategory.GiftItem>> pages) {
            super(fm);
            this.pages = pages;
        }

        @Override
        public Fragment getItem(int position) {
            return GiftChildFragment.newInstance(new ArrayList<>(pages.get(position)),categoryId);
        }

        @Override
        public int getCount() {
            return pages.size();
        }

        @Override
        public int getItemPosition(@NonNull Object object) {
            return POSITION_NONE;
        }

        public void setData(List<List<GiftCategory.GiftItem>> data) {
            this.pages = data;
            notifyDataSetChanged();
        }
    }
}
