import java.io.*;
import java.util.*;
public class Main {
	private static final Stack<Integer> stack = new Stack<>();
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		while (n-- > 0) {
			var st = new StringTokenizer(br.readLine());
			switch (st.nextToken()) {
				case "push" -> {
					int num = Integer.parseInt(st.nextToken());
					stack.push(num);
				}
				case "pop" -> {
					if(stack.empty()) System.out.println("-1");
					else System.out.println(stack.pop());
				}
				case "size" -> {
					System.out.println(stack.size());
				}
				case "empty" -> {
					if(stack.empty()) System.out.println("1");
					else System.out.println("0");
				}
				case "top" -> {
					if(stack.empty()) System.out.println("-1");
					else System.out.println(stack.peek());
				}
			}
		}
	}
}