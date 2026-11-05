import java.util.ArrayList;
import java.util.Random;
void main() {
// comment
    LinkedList<Integer> integers = new LinkedList<>();
    Random prng = new Random();
    int num = 10000000;
    for(int i = 0; i < num; i++) {
        integers.add(prng.nextInt());
    }
    long arrayListTimestamp = System.nanoTime();

    Collections.sort(integers);
    long sortTimestamp = System.nanoTime();

    int target = integers.get(num / 2);
    int index = Collections.binarySearch(integers, target);
    long searchTimestamp = System.nanoTime();

    System.out.println(sortTimestamp - arrayListTimestamp);
    System.out.println(searchTimestamp - sortTimestamp);





//    ArrayList<Integer> data = new ArrayList<>();
//
//    data.add(13);
//    data.add(3);
//    data.add(32);
//
//    Collections.sort(data);
//
//    int num = data.get(0);
//    boolean sorted = true;
//
//    for(Integer n : data) {
//        if(n < num) {
//            sorted = false;
//        }
//        num = n;
//    }
//
//    System.out.println(data.toString());
//    System.out.println(sorted);
//
//    ArrayList<Float> source_data = new ArrayList<>();
//
//    Random prng = new Random();
//    double total = 0;
//
//    int n = 1000;
//    for(int i = 0; i < n; i++) {
//        source_data.add(prng.nextFloat(-1000.0F, 1000.0F));
//        total += source_data.getLast();
//    }
//
//    System.out.println(source_data.size() == n);
//    System.out.println(total / 1000.0);
//
//    ArrayList<Repair> repairs = new ArrayList<>();
//
//    Repair repair1 = new Repair("0001", "Broken uhh steering wheel.", 100);
//    Repair repair2 = new Repair("0002", "Gas pedal sticks to floor.", 250);
//    Repair repair3 = new Repair("0003", "Minivan door won't close", 850);
//
//    repairs.add(repair1);
//    repairs.add(repair2);
//    repairs.add(repair3);
//
//    Shop shop = new Shop(repairs);
//
//    double avgTime_ms = 0.0;
//
//    int N = 3;
//    for (int i=0; i<N; ++i) {
//
//        long startTime = System.nanoTime();
//
//        // how long does it take to sum up 0.1 a million times?
//        float sum = 0.0F;
//        for (int j=0; j<1000000; ++j) {
//            sum += 0.000001F;
//        }
//
//        long endTime = System.nanoTime();
//        long diffTime = endTime - startTime;
//
//        System.out.println( "\tsum = " + sum );
//
//        // get the difference in milliseconds
//        avgTime_ms += diffTime / 1000000.0;
//
//    }
//
//    avgTime_ms = avgTime_ms / (float)N;
//    System.out.println( "Average time: " + avgTime_ms + " ms" );
}
