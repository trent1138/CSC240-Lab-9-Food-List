import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MealPlanner {
    
    private FoodList foodList;
    private Scanner scanner;
    
    public MealPlanner() {
        foodList = new FoodList();
        scanner = new Scanner(System.in);
    }
    
    public void loadFoodData(String filename) {
        try {
            File file = new File(filename);
            Scanner fileScanner = new Scanner(file);
            
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\s+");
                    
                    if (parts.length >= 4) {
                        String name = parts[0];
                        String foodGroup = parts[1];
                        int calories = Integer.parseInt(parts[2]);
                        double dailyPercentage = Double.parseDouble(parts[3]);
                        
                        Food food = new Food(name, foodGroup, calories, dailyPercentage);
                        foodList.add(food);
                    }
                }
            }
            
            fileScanner.close();
            System.out.println("Food database loaded successfully!\n");
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' not found.");
            System.out.println("Please make sure the file is in the project directory.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format in file.");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    
    public void displayMenu() {
        System.out.println("---------------------------------");
        System.out.println("Welcome to Parkland Meal Selector");
        System.out.println("---------------------------------");
        System.out.println("Please select from the following");
        System.out.println("1 - List food database");
        System.out.println("2 - Create meal by manual selection");
        System.out.println("3 - Create meal by random selection");
        System.out.println("4 - Remove foods high in calorie");
        System.out.println("5 - Exit");
        System.out.println();
    }
    
    public void createManualMeal() {
        Food[] selectedFoods = new Food[3];
        
        for (int i = 0; i < 3; i++) {
            Food food = null;
            while (food == null) {
                System.out.print("Enter food name: ");
                String name = scanner.nextLine().trim();
                food = foodList.findFood(name);
                
                if (food == null) {
                    System.out.println("Food " + name + " not in database, try again");
                }
            }
            selectedFoods[i] = food;
        }
        
        displayMeal(selectedFoods);
    }
    
    public void createRandomMeal() {
        if (foodList.getSize() < 3) {
            System.out.println("Not enough foods in database to create a meal.");
            return;
        }
        
        Food[] selectedFoods = new Food[3];
        for (int i = 0; i < 3; i++) {
            selectedFoods[i] = foodList.getRandomFood();
        }
        
        displayMeal(selectedFoods);
    }
    
    private void displayMeal(Food[] foods) {
        int totalCalories = 0;
        double totalDailyPercentage = 0.0;
        
        System.out.println("===============================");
        System.out.println("Your selected meal");
        System.out.print("Foods: ");
        
        for (int i = 0; i < foods.length; i++) {
            System.out.print(foods[i].getName());
            if (i < foods.length - 1) {
                System.out.print(" ");
            }
            totalCalories += foods[i].getCalories();
            totalDailyPercentage += foods[i].getDailyPercentage();
        }
        
        System.out.println();
        System.out.println("Total calorie count: " + totalCalories);
        System.out.printf("Total daily percentage: %.0f%%\n", totalDailyPercentage * 100);
        System.out.println("===============================");
        System.out.println();
    }
    
    public void removeHighCalorieFoods() {
        System.out.print("Enter calorie limit: ");
        
        try {
            int calorieLimit = Integer.parseInt(scanner.nextLine().trim());
            foodList.removeHighCalorieFoods(calorieLimit);
            System.out.println();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
    
    public void run() {
        loadFoodData("foods.txt");
        
        if (foodList.isEmpty()) {
            System.out.println("No food data loaded. Exiting program.");
            return;
        }
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("Your choice: ");
            String choice = scanner.nextLine().trim();
            System.out.println();
            
            switch (choice) {
                case "1":
                    foodList.listAll();
                    break;
                case "2":
                    createManualMeal();
                    break;
                case "3":
                    createRandomMeal();
                    break;
                case "4":
                    removeHighCalorieFoods();
                    break;
                case "5":
                    System.out.println("Thank you for using Parkland Meal Selector!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
                    System.out.println();
            }
        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        MealPlanner planner = new MealPlanner();
        planner.run();
    }
}