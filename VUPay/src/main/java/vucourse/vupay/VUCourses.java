
package vucourse.vupay;

class VUCourses {
          String moduleName;
    String moduleCode;
    double tuition;

    public VUCourses(String moduleName, String moduleCode, double tuition) {
        this.moduleName = moduleName;
        this.moduleCode = moduleCode;
        this.tuition = tuition;
    }

    public void displayCourse() {
        System.out.println("Module: " + moduleName);
        System.out.println("Code: " + moduleCode);
        System.out.println("Tuition: " + tuition);
    }
}
    

