package Fundamentals.Fundamentals_6;

public class Songs {


    private String typeList;
    private String name;
    private String time;


    public Songs(String typeList, String name, String time) {

        this.typeList = typeList;
        this.name = name;
        this.time = time;
    }

    public String getTypeList() {
        return this.typeList;
    }

    public void setTypeList(String typeList) {
        this.typeList = typeList;
    }

    public String getName() {
        return this.name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getTime(String time) {
        return this.time;
    }

    public void setTime(String time) {
        this.time = time;
    }

}
