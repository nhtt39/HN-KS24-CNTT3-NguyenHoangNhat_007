import java.util.*;

public class finalTestBai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử");
        List<Integer> list = new ArrayList<>();

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

        System.out.println("Nhập phần tử");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // tìm max
        int max = list.get(0);
        for (int num : list) {
            if (num > max) {
                max = num;
            }
        }

        // sắp xếp
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        // tính chẵn lẻ
        double sum = 0;
        int even = 0, odd = 0;

        for (int num : list) {
            sum += num;

            if (num % 2 == 0)
                even++;
            else
                odd++;
        }

        // tính trung bình
        double avg = sum / list.size();

        System.out.println("Max: " + max);

        System.out.print("Sorted list:");
        for (int num : list) {
            System.out.print(" " + num);
        }

        System.out.println("\nAverage: " + avg);
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);

    }
}