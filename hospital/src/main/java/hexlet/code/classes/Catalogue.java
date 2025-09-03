package hexlet.code.classes;

import java.util.List;

public class Catalogue {
    private List<Department> departmentList;


    public Catalogue(List<Department> departmentList) {
        this.departmentList = departmentList;
    }

    public List<Department> getDepartmentList() {
        return departmentList;
    }

    public void setDepartmentList(List<Department> departmentList) {
        this.departmentList = departmentList;
    }
}
