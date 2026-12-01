import java.io.*;
import java.util.*;
public class Main {
	public static void main(String[] args) throws IOException {
		var br = new  BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		Stack<Integer> stack = new Stack<>();
		while (n-- > 0) {
			int num = Integer.parseInt(br.readLine());
			if(num == 0 && !stack.isEmpty()) {
				stack.pop();
				continue;
			}
			stack.push(num);
		}
		System.out.println(stack.stream()
			.reduce(0, Integer::sum));
	}
}