import Classes.Car;
import Classes.CarService;
import Classes.InMemoryRepository;
import Classes.Review;
import Interfaces.Repository;
import enums.FuelType;
import enums.SortField;
import enums.Transmission;

public class Main {
    public static void main(String[] args) {
        Repository<Car> carRepo = new InMemoryRepository<>();
        Repository<Review> reviewRepo = new InMemoryRepository<>();
        CarService service = new CarService(carRepo, reviewRepo);

        Car c1 = service.AddCar(new Car("BMW","M5",2022, FuelType.PETROL, Transmission.AUTOMATIC,90000));
        Car c2 = service.AddCar(new Car("Tesla","Model 3",2023,FuelType.ELECTRIC,Transmission.AUTOMATIC,50000));

        service.AddReview(new Review(c1.getId(),"Mehemmed",5,"beast"));
        service.AddReview(new Review(c1.getId(),"Ekber",4,"nice"));
        service.AddReview(new Review(c2.getId(),"Nuray",5,"queen"));

        System.out.println("All cars:");
        service.sortBy(SortField.BRAND,true).forEach(System.out::println);

        System.out.println("\nTop rated:");
        service.topNByRating(3).forEach(System.out::println);

        System.out.println("\nFilter electric:");
        service.filter(c -> c.getFuelType()==FuelType.ELECTRIC).forEach(System.out::println);
    }
}