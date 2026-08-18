package Test;
import java.util.Scanner;

public class Session04_B3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Ma trận nhiệt độ 7 ngày x 3 khung giờ
        double[][] tempMatrix = new double[7][3];
        String[] days = {"Thứ 2", "Thứ 3", "Thứ 4", "Thứ 5", "Thứ 6", "Thứ 7", "Chủ nhật"};
        String[] times = {"Sáng 06h", "Trưa 12h", "Tối 18h"};
        System.out.println("--- NHẬP DỮ LIỆU QUAN TRẮC NHIỆT ĐỘ 7 NGÀY (7x3) ---");
        // Nhập dữ liệu
        for (int i = 0; i < 7; i++) {
            System.out.println("\n[" + days[i] + "]");
            for (int j = 0; j < 3; j++) {
                System.out.print(times[j] + ": ");
                tempMatrix[i][j] = scanner.nextDouble();
            }
        }
        // Tính trung bình từng ngày
        double[] dailyAverage = new double[7];
        for (int i = 0; i < 7; i++) {
            double sum = 0;
            for (int j = 0; j < 3; j++) {
                sum += tempMatrix[i][j];
            }
            dailyAverage[i] = sum / 3;
        }
        // Tính trung bình từng khung giờ
        double[] timeAverage = new double[3];
        for (int j = 0; j < 3; j++) {
            double sum = 0;
            for (int i = 0; i < 7; i++) {
                sum += tempMatrix[i][j];
            }
            timeAverage[j] = sum / 7;
        }
        // Tính nhiệt độ trung bình cả tuần
        double total = 0;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 3; j++) {
                total += tempMatrix[i][j];
            }
        }
        double weeklyAverage = total / 21;
        // Hiển thị kết quả
        System.out.println();
        System.out.println("+-------------------------------------------------------------------+");
        System.out.println("|              BẢN ĐỒ NHIỆT ĐỘ KHÍ TƯỢNG TUẦN (7x3)               |");
        System.out.println("+------------+------------+------------+------------+--------------+");
        System.out.printf("| %-10s | %-10s | %-10s | %-10s | %-12s |%n",
                "Ngày", "Sáng 06h", "Trưa 12h", "Tối 18h", "TB Ngày");
        System.out.println("+------------+------------+------------+------------+--------------+");
        for (int i = 0; i < 7; i++) {
            System.out.printf(
                    "| %-10s | %8.2f °C | %8.2f °C | %8.2f °C | %10.2f °C |%n",
                    days[i], tempMatrix[i][0], tempMatrix[i][1], tempMatrix[i][2], dailyAverage[i]
            );
        }
        System.out.println("+------------+------------+------------+------------+--------------+");
        System.out.printf(
                "| %-10s | %8.2f °C | %8.2f °C | %8.2f °C | %10.2f °C |%n", "TB CẢ TUẦN",
                timeAverage[0], timeAverage[1], timeAverage[2], weeklyAverage
        );
        System.out.println("+------------+------------+------------+------------+--------------+");
    }
}
