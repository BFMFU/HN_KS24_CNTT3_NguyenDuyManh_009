import java.util.*;
import java.util.regex.Pattern;

public class Bai02 {
	public static void main(String[] args) {
		Map<Integer,String> map=new HashMap<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Nhập danh sách email(nhập chuỗi): ");
		String email=sc.nextLine();
		if(email.isEmpty()){
			System.err.println("Lỗi: Chuỗi không hợp lệ");
		} else{
			String[] emails=email.split(";");
			int validEmail=0;
			int unValidEmail=0;
			int total=0;
			Pattern pattern= Pattern.compile("[A-z0-9]+@[A-z0-9]+\\.+[A-z0-9]+\\.*[A-z0-9]+");
			int currentNumber=1;
			for(int i=0;i<emails.length;i++){
				if(pattern.matcher(emails[i]).matches()){
					map.put(currentNumber,emails[i]);
					currentNumber++;
				} else{
					unValidEmail++;
				}
				total++;
			}
			for(Map.Entry<Integer,String> entry:map.entrySet()){
				validEmail++;
			}
			System.out.println("=========Kêt quả==========");
			System.out.println("Tổng số email nhập vào: "+total);
			System.out.println("Số email hợp lệ: "+ validEmail);
			System.out.println("Số email không hợp lệ: " + unValidEmail);
			System.out.println();
			System.out.println("Email được sắp xếp theo alphabet: ");
			Collection values=map.values();
			String[] sortedString=new String[values.size()];
			int current=0;
			for(Object value:values){
				sortedString[current++]=value.toString();
			}
			for(int i=0;i<sortedString.length;i++){
				for(int j=i+1;j<sortedString.length;j++){
					if(sortedString[i].compareTo(sortedString[j])>0){
						String temp=sortedString[i];
						sortedString[i]=sortedString[j];
						sortedString[j]=temp;
					}
				}
			}
			for(int i=0;i<sortedString.length;i++){
				System.out.println(sortedString[i]);
			}
		}
	}
}
