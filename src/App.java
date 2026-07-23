import controllers.ProjectController;
import data.ProjectData;

public class App {
    public static void main(String[] args) throws Exception {

        nuevo();

    }

    public static void nuevo() {
        ProjectData niose = new ProjectData();
        ProjectController obi = new ProjectController();
        obi.FilterAndOrderProject(niose, 10);

        System.out.println(obi);
    }
}
