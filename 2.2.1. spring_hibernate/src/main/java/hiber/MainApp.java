package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.CarService;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      List<User> users = new ArrayList<>();
      users.add(new User("User1", "Lastname1", "user1@mail.ru"));
      users.add(new User("User2", "Lastname2", "user2@mail.ru"));
      users.add(new User("User3", "Lastname3", "user3@mail.ru"));
      users.add(new User("User4", "Lastname4", "user4@mail.ru"));

      for (User user : users) {
         userService.add(user);
      }

      CarService carService = context.getBean(CarService.class);

      List<Car> cars = new ArrayList<>();
      cars.add(new Car("Car1", 2001));
      cars.add(new Car("Car2", 2002));
      cars.add(new Car("Car3", 2003));
      cars.add(new Car("Car4", 2004));

      for (Car car : cars) {
         carService.addCar(car);
         System.out.println("Saved car: " + car.getModel() + " (" + car.getSeries() + ")");
      }

      users = userService.listUsers();
      cars = carService.listCars();

      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println();
      }

      for (Car car : cars) {
         System.out.println("Id = "+car.getId());
         System.out.println("Model = "+car.getModel());
         System.out.println("Series = "+car.getSeries());
         System.out.println();
      }

      users = userService.listUsers();
      for (int i = 0; i < users.size(); i++) {
         User user = users.get(i);
         Car car = cars.get(i);
         user.setCar(car);
         userService.update(user);
      }


users = userService.listUsers();

      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println("Car = " + user.getCar().getModel() +
                 " (" + user.getCar().getSeries() + ")");
         System.out.println();
      }

      User userByCar = userService.getUserByCar("Car4", 2004);
      System.out.println(userByCar.toString());


      context.close();
   }
}
