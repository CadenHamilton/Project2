import java.util.ArrayList;
import java.util.Random;
void main() {
    ArrayList<Integer> data = new ArrayList<>();

    data.add(13);
    data.add(3);
    data.add(32);

    Collections.sort(data);

    int num = data.get(0);
    boolean sorted = true;

    for(Integer n : data) {
        if(n < num) {
            sorted = false;
        }
        num = n;
    }

    System.out.println(data.toString());
    System.out.println(sorted);

    //ArrayList<Repair> repairs = new ArrayList<>();
}
