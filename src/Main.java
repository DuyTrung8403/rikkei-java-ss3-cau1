import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên khách hàng:");
        String cusName = sc.nextLine();
        System.out.println("Nhâp tên sản phẩm:");
        String proName = sc.nextLine();
        System.out.println("Nhập giá sản phẩm:");
        double proPrice = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập số lượng sản phẩm mua");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.println("Khách có thẻ thành viên hay không (true/false)");
        boolean isCard = Boolean.parseBoolean(sc.nextLine());

        double amount = proPrice * quantity;
        double discount = 0;
        if(isCard){
            discount =amount * 0.1;
        }
        double vat = amount * 0.08;
        double totalAmount = amount - discount + vat;

        System.out.println("Khách hàng: " + cusName);
        System.out.println("Sản phẩm: " + proName);
        System.out.println("Giá: " + (long)proPrice + " VNĐ");
        System.out.println("Số lượng: " + quantity);
        System.out.println("Thành tiền: " + (long)amount + " VNĐ");
        System.out.println("Giảm giá: " + (long)discount + " VNĐ");
        System.out.println("Tiền VAT: " + (long)vat + " VNĐ");
        System.out.println("Tổng tiền thanh toán: " + (long)totalAmount + " VNĐ");
    }
}