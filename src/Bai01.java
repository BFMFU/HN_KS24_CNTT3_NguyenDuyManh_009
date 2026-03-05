import java.util.*;

public class Bai01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> list = new ArrayList<Integer>();
		System.out.print("Nhập số lượng sản phẩm: ");
		int n = Integer.parseInt(sc.nextLine());
		if (n<=0){
			System.err.println("Lỗi: Số sản phẩm phải > 0");
		} else {
			for (int i = 1; i <= n; i++) {
				System.out.print("Nhập số lượng cho sản phẩm thứ " + i +": ");
				int p = Integer.parseInt(sc.nextLine());
				list.add(p);
			}
			System.out.println("=======Kết quả======");
			int sum = 0;
			for(Integer i : list) {
				sum += i;
			}
			double avg=(double)sum/n;
			System.out.println("Tổng giá trị hàng hóa: "+sum + " VND");
			System.out.println("Giá trung bình: "+ avg + " VND");
			int countOver=0;
			int countUnder=0;
			for(Integer i : list) {
				if(i>1000000) {
					countOver++;
				} else if(i<100000){
					countUnder++;
				}
			}
			System.out.println();
			System.out.println("Số sản phẩm có giá > 1.000.000: "+countOver);
			System.out.println("Số sản phẩm có giá < 100.000: " +countUnder);
			System.out.println();
			System.out.println("Danh sách giá sau khi loại bỏ trùng: ");
			Set<Integer> set = new HashSet<Integer>();
			for (Integer i : list) {
				set.add(i);
			}
			for (Integer i : set) {
				System.out.println(i);
			}
			System.out.println("Số mức giá khác nhau: "+ set.size());
		}
	}
}
