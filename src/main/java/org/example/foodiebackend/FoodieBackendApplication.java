package org.example.foodiebackend;

import lombok.RequiredArgsConstructor;
import org.example.foodiebackend.dao.DishDao;
import org.example.foodiebackend.dao.RestaurantCategoryDao;
import org.example.foodiebackend.dao.RestaurantDao;
import org.example.foodiebackend.entity.Dish;
import org.example.foodiebackend.entity.Restaurant;
import org.example.foodiebackend.entity.RestaurantCategory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;

@SpringBootApplication
@RequiredArgsConstructor
public class FoodieBackendApplication {

    private  final RestaurantDao restaurantDao;
    private final RestaurantCategoryDao restaurantCategoryDao;
    private final DishDao dishDao;

    @Bean @Transactional @Profile("dev")
    public ApplicationRunner runner(){
        return args -> {
          RestaurantCategory restaurantCategory1 = new  RestaurantCategory();
          restaurantCategory1.setCategoryName("Chinese Restaurant");
          RestaurantCategory restaurantCategory2 = new  RestaurantCategory();
          restaurantCategory2.setCategoryName("French Restaurant");
          RestaurantCategory restaurantCategory3 = new  RestaurantCategory();
          restaurantCategory3.setCategoryName("Germany Restaurant");

          Restaurant restaurant =new Restaurant(
                  "Shwe min","shwemin@email","111-111-111", LocalTime.of(9,10),LocalTime.of(22,30),"12st"
          );
          Restaurant restaurant1 = new Restaurant(
                  "Shwe Aung","aung@email","111-111-222", LocalTime.of(9,10),LocalTime.of(22,30),"13st"
          );
          Restaurant restaurant2 = new Restaurant(
                  "Shwe Sein","sein@email","111-111-333", LocalTime.of(9,10),LocalTime.of(22,30),"14st"
          );
          Restaurant restaurant3 = new Restaurant(
                  "Shwe Kyaw","kyaw@email","111-111-444", LocalTime.of(9,10),LocalTime.of(22,30),"15st"
          );
          Restaurant restaurant4 = new Restaurant(
                  "Shwe Naing","naing@email","111-111-555", LocalTime.of(9,10),LocalTime.of(22,30),"16st"
          );

          restaurantCategory1.addRestaurant(restaurant);
          restaurantCategory2.addRestaurant(restaurant1);
          restaurantCategory3.addRestaurant(restaurant2);
          restaurantCategory1.addRestaurant(restaurant3);
          restaurantCategory2.addRestaurant(restaurant4);



            var dish1 = new Dish("Yorkshire Lamb Patties", "Lamb patties which melt in your mouth, and are quick and easy to make. Served hot with a crisp salad.", 14.00, "62908867a48e4.jpg");
            var dish2 = new Dish("Lobster Thermidor", "Lobster Thermidor is a French dish of lobster meat cooked in a rich wine sauce, stuffed back into a lobster shell, and browned.", 36.00, "629089fee52b9.jpg");
            var dish3 = new Dish("Chicken Madeira", "Chicken Madeira, like Chicken Marsala, is made with chicken, mushrooms, and a special fortified wine. But, the wines are different;", 23.00, "62908bdf2f581.jpg");
            var dish4 = new Dish("Stuffed Jacket Potatoes", "Deep fry whole potatoes in oil for 8-10 minutes or coat each potato with little oil. Mix the onions, garlic, tomatoes, and mushrooms. Add yogurt, ginger, garlic, chilies, coriander.", 8.00, "62908d393465b.jpg");
            var dish5 = new Dish("Pink Spaghetti Gamberoni", "Spaghetti with prawns in a fresh tomato sauce. This dish originates from Southern Italy with the combination of prawns, garlic, chili, and pasta.", 21.00, "606d7491a9d13.jpg");
            var dish6 = new Dish("Cheesy Mashed Potato", "Deliciously Cheesy Mashed Potato. The ultimate mash for your Thanksgiving table or the perfect accompaniment to vegan sausage casserole.", 5.00, "606d74c416da5.jpg");
            var dish7 = new Dish("Crispy Chicken Strips", "Fried chicken strips, served with special honey mustard sauce.", 8.00, "606d74f6ecbbb.jpg");
            var dish8 = new Dish("Lemon Grilled Chicken And Pasta", "Marinated rosemary grilled chicken breast served with mashed potatoes and your choice of pasta.", 11.00, "606d752a209c3.jpg");
            var dish9 = new Dish("Vegetable Fried Rice", "Chinese rice wok with cabbage, beans, carrots, and spring onions.", 5.00, "606d7575798fb.jpg");
            var dish10 = new Dish("Prawn Crackers", "12 pieces deep-fried prawn crackers.", 7.00, "606d75a7e21ec.jpg");
            var dish11 = new Dish("Spring Rolls", "Lightly seasoned shredded cabbage, onion, and carrots, wrapped in house-made spring roll wrappers, deep fried to golden brown.", 6.00, "606d75ce105d0.jpg");
            var dish12 = new Dish("Manchurian Chicken", "Chicken pieces slow-cooked with spring onions in our house-made Manchurian style sauce.", 11.00, "606d7600dc54c.jpg");
            var dish13 = new Dish("Buffalo Wings", "Fried chicken wings tossed in spicy Buffalo sauce served with crisp celery sticks and Blue cheese dip.", 11.00, "606d765f69a19.jpg");
            var dish14 = new Dish("Mac N Cheese Bites", "Served with our traditional spicy queso and marinara sauce.", 9.00, "606d768a1b2a1.jpg");
            var dish15 = new Dish("Signature Potato Twisters", "Spiral sliced potatoes, topped with our traditional spicy queso, Monterey Jack cheese, pico de gallo, sour cream, and fresh cilantro.", 6.00, "606d76ad0c0cb.jpg");
            var dish16 = new Dish("Meatballs Penne Pasta", "Garlic-herb beef meatballs tossed in our house-made marinara sauce and penne pasta topped with fresh parsley.", 10.00, "606d76eedbb99.jpg");

            restaurant.addDish(dish1);
            restaurant.addDish(dish2);
            restaurant.addDish(dish3);
            restaurant1.addDish(dish4);
            restaurant1.addDish(dish5);
            restaurant1.addDish(dish6);
            restaurant2.addDish(dish7);
            restaurant2.addDish(dish8);
            restaurant2.addDish(dish9);
            restaurant3.addDish(dish10);
            restaurant3.addDish(dish11);
            restaurant4.addDish(dish12);
            restaurant4.addDish(dish13);
            restaurant4.addDish(dish14);
            restaurant4.addDish(dish15);
            restaurant2.addDish(dish16);


            restaurantCategoryDao.save(restaurantCategory1);
            restaurantCategoryDao.save(restaurantCategory2);
            restaurantCategoryDao.save(restaurantCategory3);
            restaurantDao.save(restaurant);
            restaurantDao.save(restaurant1);
            restaurantDao.save(restaurant2);
            restaurantDao.save(restaurant3);
            restaurantDao.save(restaurant4);
        };

    }


    public static void main(String[] args) {
        SpringApplication.run(FoodieBackendApplication.class, args);
    }

}
