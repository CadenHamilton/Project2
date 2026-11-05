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

    ArrayList<Float> source_data = new ArrayList<>();

    Random prng = new Random();
    double total = 0;

    int N = 1000;
    for(int i = 0; i < N; i++) {
        source_data.add(prng.nextFloat(-1000.0F, 1000.0F));
        total += source_data.getLast();
    }

    System.out.println(source_data.size() == N);
    System.out.println(total / 1000.0);

    ArrayList<Repair> repairs = new ArrayList<>();

    Repair repair1 = new Repair("0001", "Broken uhh steering wheel.", 100);
    Repair repair2 = new Repair("0002", "Gas pedal sticks to floor.", 250);
    Repair repair3 = new Repair("0003", "Minivan door won't close", 850);

    repairs.add(repair1);
    repairs.add(repair2);
    repairs.add(repair3);

    Shop shop = new Shop(repairs);
}
