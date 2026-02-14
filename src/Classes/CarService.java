package Classes;

import Interfaces.Criteria;
import Interfaces.Repository;
import enums.SortField;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;


public class CarService {
    private Repository<Car> cars;
    private Repository<Review> reviews;

    public CarService(Repository<Car> cars,Repository<Review> reviews){
        this.cars = cars;
        this.reviews = reviews;
    }
    public Car AddCar(Car c) {
        return cars.save(c);
    }
    public Review AddReview(Review r) {
        return reviews.save(r);
    }
    public OptionalDouble getAverageRating(UUID carId) {
        return reviews.findAll().stream().filter(r -> r.getCarId().equals(carId)).mapToInt(Review::getRating).average();
    }
    public List<Car> filter(Criteria<Car> c) {
        List<Car> result = new ArrayList<>();
        for (Car car : cars.findAll()) {
            if (c.test(car)) result.add(car);
        }
        return result;
    }
    public List<Car> search(Predicate<Car> p) {
        return cars.findAll().stream().filter(p).toList();
    }
    public List<Car> transform(Function<Car,Car> f) {
        List<Car> res = new ArrayList<>();
        for (Car c : cars.findAll()) res.add(f.apply(c));
        return res;
    }
    public List<Car> sortBy(SortField field, boolean asc) {
        List<Car> list = new ArrayList<>(cars.findAll());
        Comparator<Car> comp = comparatorFor(field);
        if (!asc)
            comp = comp.reversed();
        list.sort(comp);
        return list;
    }
    public List<Car> topNByRating(int n) {
        return cars.findAll().stream().sorted((a,b)->Double.compare(getAverageRating(b.getId()).orElse(0), getAverageRating(a.getId()).orElse(0))).limit(n).toList();
    }
    public static Comparator<Car> comparatorFor(SortField f) {
        return switch (f) {
            case BRAND -> Comparator.comparing(Car::getBrand);
            case MODEL -> Comparator.comparing(Car::getModel);
            case YEAR -> Comparator.comparingInt(Car::getYear);
            case PRICE -> Comparator.comparingDouble(Car::getBasePrice);
            case RATING -> Comparator.comparingDouble(c -> 0);
        };
    }


}
