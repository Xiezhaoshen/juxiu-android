package com.benben.Base;

public class FileBean {

    /**
     * id : 5721
     * path : https://zhongben-crm.oss-cn-zhangjiakou.aliyuncs.com/uploads/images/20211122/c68e17b21d3b45f367d41ba917e68186.png
     * thumb :
     */

    private String id;
    private String path;
    private String thumb;

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getThumb() {
        return thumb;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }
}
