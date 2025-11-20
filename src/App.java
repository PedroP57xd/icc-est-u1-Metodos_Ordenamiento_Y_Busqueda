import controllers.Controller;
import controllers.SerchMethods;
import controllers.SortingMethods;
import models.Person;
import views.View;

public class App {
    public static void main(String[] args) throws Exception {
            View view = new View();
        Person[] persons = new Person[10];
        SortingMethods sortingMethods = new SortingMethods();
        SerchMethods serchMethods = new SerchMethods();

        Controller controller = new Controller(view, persons, sortingMethods, serchMethods);

        controller.start();
    }
    
}
