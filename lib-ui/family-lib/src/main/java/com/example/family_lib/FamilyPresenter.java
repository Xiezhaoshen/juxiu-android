package com.example.family_lib;

import android.app.Activity;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.RoomDetailsBean;
import com.blankj.utilcode.util.ActivityUtils;
import com.example.family_lib.activity.FamilyMineActivity;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.bean.FamilyRoomBean;
import com.example.family_lib.bean.ZhuboListBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2024/12/31 16:41
 *
 * @author bcai
 * @类说明
 */
public class FamilyPresenter extends BaseMVPPresenter {
    private Activity mActivity;

    private PresenterView mView;

    public FamilyPresenter(Activity activity, PresenterView view) {
        this.mActivity = activity;
        this.mView = view;
    }

    public void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE)).addParam("configGroup", configGroup).addParam("configName", configKey).build().getAsync(new ICallback<ConfigValueBean>() {
            @Override
            public void onSuccess(ConfigValueBean response) {
                mView.getConfigValue(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }

        });
    }

    /**
     * @param page
     * @param sortType 排序类型（0.默认排序，1.创建时间，2人气值）
     */
    public void getRecommendFamilyList(int page, int sortType) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", 10);
        params.put("sortType", sortType);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_LIST))
                .addParams(params)
                .setLoading(true)
                .build().getAsync(true, new ICallback<ListBean<FamilyBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyBean> response) {
                        if (response != null && response.getRows() != null) {
                            mView.getFamilyListSuccess(response.getRows());
                        } else {
                            mView.getFamilyListSuccess(new ArrayList<>());
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getFamilyList(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", 10);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_LIST))
                .addParams(params)
                .setLoading(true)
                .build().getAsync(true, new ICallback<ListBean<FamilyBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyBean> response) {
                        if (response != null && response.getRows() != null) {
                            mView.getFamilyListSuccess(response.getRows());
                        } else {
                            mView.getFamilyListSuccess(new ArrayList<>());
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getFamilyAdd(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", id);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_ADD))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.getFamilyAddSuccess(response, id, position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getFamilyApplyUser(String familyId, int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", familyId);
        params.put("applyStatus", 0);
        params.put("pageNum", page);
        params.put("pageSize", 10);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_USER_LIST))
                .addParams(params)
                .build().postAsync(true, new ICallback<ListBean<ZhuboListBean>>() {
                    @Override
                    public void onSuccess(ListBean<ZhuboListBean> response) {
                        mView.getFamilyApplyUserSuccess(response.getRows());
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void setApplyAgree(String familyId, String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", familyId);
        params.put("status", 1);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_APPROVE))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.setApplyAgreeSuccess(id, position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void setApplyRefuse(String familyId, String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", familyId);
        params.put("status", 2);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_APPROVE))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.setApplyRefuseSuccess(id, position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getFamilyCreate(String photoUri, String name, String peopleNumber, String userName, String userPhone, String content) {
        getFamilyCreate(photoUri, name, peopleNumber, userName, userPhone, content, 1);
    }

    public void getFamilyCreate(String photoUri, String name, String peopleNumber, String userName, String userPhone, String content, int type) {
        Map<String, Object> params = new HashMap<>();
        params.put("avatar", photoUri);
        params.put("linkman", userName);
        params.put("anchorNum", peopleNumber);
        params.put("name", name);
        params.put("contactWay", userPhone);
        params.put("intro", content);
        params.put("type", type);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_CREATE))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.getFamilyCreateSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getFamilyInfo(String familyId) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", familyId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO))
                .addParams(params)
                .build().getAsync(true, new ICallback<FamilyInfoBean>() {
                    @Override
                    public void onSuccess(FamilyInfoBean response) {
                        mView.getFamilyInfoSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    /**
     * 公会进度信息
     */
    public void getFamilyApply() {
        Map<String, Object> params = new HashMap<>();
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_PROGRESS))
                .addParams(params)
                .build().getAsync(true, new ICallback<FamilyInfoBean>() {
                    @Override
                    public void onSuccess(FamilyInfoBean response) {
                        mView.getFamilyApplySuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void getApplyCount(String unionId) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", unionId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_APPLY_COUNT))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.getFamilyApplyCountSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void getFamilyRoomList(String familyId, int page) {

        Map<String, Object> params = new HashMap<>();
        params.put("unionId",familyId);
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_CHAT_LIST))
                .addParams(params)
                .build().postAsync(true, new ICallback<ListBean<FamilyRoomBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyRoomBean> response) {
                        mView.getFamilyRoomListSuccess(response.getRows(), response.getTotal() + "");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void setFamilyIntro(String familyId, String msg) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", familyId);
        params.put("intro", msg);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_UPDATE))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.setFamilyIntroSuccess(response, msg);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getRoom(String roomId) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", roomId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_ROOM_DETAILS))
                .addParams(params)
                .build().postAsync(true, new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        mView.getRoomSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getOpenRoom(String roomId) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", roomId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_ROOM_DETAILS_OPEN))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.getOpenRoomSuccess(roomId);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void getDelRoom(String roomId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", roomId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_ROOM_DETAILS_DEL))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.getDelRoomSuccess(position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void setFamilyClose(String familyId) {

    }

    public void getFamilyPeople(String roomId, String name,int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", 20);
        params.put("unionId", roomId);
        params.put("name", name);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_UNION_UNIONANCHORLIST))
                .addParams(params).build()
                .postAsync(new ICallback<ListBean<ZhuboListBean>>() {
                    @Override
                    public void onSuccess(ListBean<ZhuboListBean> response) {
                        mView.getFamilyPeopleSuccess(response.getRows());
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void setFamilyCancelUser(String id, String familyId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", id);
        params.put("unionId", familyId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_USER_REMOVE))
                .addParams(params).build()
                .postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.setFamilyCancelUserSuccess(position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void setFamilyMakeOverUser(String id, String familyId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("userId", id);
        params.put("unionId", familyId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_USER_TRANSFER))
                .addParams(params).build()
                .postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.setFamilyMakeOverUserSuccess(position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void setFamilyOpen(String familyId, int i) {
        Map<String, Object> params = new HashMap<>();
        params.put("isJoin", i);
        params.put("unionId", familyId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_JOIN_SET))
                .addParams(params).build()
                .postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.setFamilyOpenSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }

    public void exitFamily(String familyId) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", familyId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_OUT))
                .addParams(params).build()
                .postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.exitFamily(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.onFail(errorMsg);
                    }
                });
    }
public void forceFamily(String familyId) {
    ProRequest.get(mActivity)
            .setUrl(BaseRequestApi.URL_OUT_FAMILY_FORCE)
            .addParam("unionId",familyId)
            .build()
            .postAsync(new ICallback<Object>() {
                @Override
                public void onSuccess(Object response) {
                    mView.forceFamily(response);
                }

                @Override
                public void onFail(String errorCode, String errorMsg) {

                }

            });
}

    public interface PresenterView {
        void onFail(String errorMsg);

        default void getFamilyListSuccess(List<FamilyBean> rows) {
        }

        default void getFamilyAddSuccess(String response, String id, int position) {
        }

        default void getFamilyApplyUserSuccess(List<ZhuboListBean> rows) {
        }

        default void setApplyAgreeSuccess(String id, int position) {
        }

        default void setApplyRefuseSuccess(String id, int position) {
        }

        default void getFamilyCreateSuccess(String response) {
        }

        default void getFamilyInfoSuccess(FamilyInfoBean response) {
        }

        default void setFamilyIntroSuccess(String response, String msg) {
        }

        default void getFamilyRoomListSuccess(List<FamilyRoomBean> rows, String total) {
        }

        default void getRoomSuccess(RoomDetailsBean response) {
        }

        default void getOpenRoomSuccess(String response) {
        }

        default void getDelRoomSuccess(int position) {
        }

        default void getFamilyPeopleSuccess(List<ZhuboListBean> rows) {
        }

        default void setFamilyCancelUserSuccess(int position) {
        }

        default void setFamilyMakeOverUserSuccess(int position) {
        }

        default void setFamilyOpenSuccess(String msg) {
        }

        default void getConfigValue(ConfigValueBean response) {
        }

        default void getFamilyApplySuccess(FamilyInfoBean response) {
        }

        ;

        default void getFamilyApplyCountSuccess(String response) {
        }

        default void exitFamily(String response){};

        default void forceFamily(Object response){

        }

    }
}
