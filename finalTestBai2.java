import java.util.*;

public class finalTestBai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập chuỗi");
        String input = sc.nextLine();

        if (input.trim().isEmpty()) {
            System.out.println("Chuỗi không hợp lệ");
            return;
        }

        input = input.toLowerCase();

        // sử dụng map để lưu, đếm số lần xuất hiện của ký tự
        Map<Character, Integer> map = new HashMap<>();

        for (char c : input.toCharArray()) {
            if (c == ' ')
                continue;

            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        List<Character> keys = new ArrayList<>(map.keySet());

        for (int i = 0; i < keys.size() - 1; i++) {
            for (int j = i + 1; j < keys.size(); j++) {
                if (keys.get(i) > keys.get(j)) {
                    char temp = keys.get(i);
                    keys.set(i, keys.get(j));
                    keys.set(j, temp);
                }
            }
        }

        // tính ký tự xuất hiện nhiều nhất
        int max = 0;

        for (char c : keys) {
            int count = map.get(c);
            System.out.println(c + " xuất hiện: " + count + " lần");

            if (count > max)
                max = count;
        }

        System.out.println("Ký tự xuất hiện nhiều nhất (" + max + " lần)");
    }
}