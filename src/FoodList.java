
import java.util.Random;

public class FoodList {
    
    private class Node {
        Food data;
        Node next;
        
        Node(Food data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node head;
    private int size;
    
    public FoodList() {
        head = null;
        size = 0;
    }
    
    public void add(Food food) {
        Node newNode = new Node(food);
        
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    public void listAll() {
        System.out.println("============================================================================");
        System.out.printf("%-20s%-20s%-20s%-20s\n", 
                         "Name", "Food Group", "Calories", "Daily percentage");
        System.out.println("============================================================================");
        
        Node current = head;
        while (current != null) {
            System.out.println(current.data.toFormattedString());
            current = current.next;
        }
        System.out.println();
    }
    
    public Food findFood(String name) {
        Node current = head;
        while (current != null) {
            if (current.data.getName().equalsIgnoreCase(name)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    
    public Food getRandomFood() {
        if (size == 0) {
            return null;
        }
        
        Random rand = new Random();
        int randomIndex = rand.nextInt(size);
        
        Node current = head;
        for (int i = 0; i < randomIndex; i++) {
            current = current.next;
        }
        
        return current.data;
    }
    
    public void removeHighCalorieFoods(int calorieLimit) {
        while (head != null && head.data.getCalories() > calorieLimit) {
            head = head.next;
            size--;
        }
        
        if (head != null) {
            Node current = head;
            while (current.next != null) {
                if (current.next.data.getCalories() > calorieLimit) {
                    current.next = current.next.next;
                    size--;
                } else {
                    current = current.next;
                }
            }
        }
    }
    
    public int getSize() {
        return size;
    }
    
    public boolean isEmpty() {
        return head == null;
    }
}