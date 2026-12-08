import java.io.*;
import java.util.*;
public class Main {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine()); // 명령어의 개수
		var deque = new ArrayDeque<Integer>();
		var sb = new StringBuilder();
		while(n-- > 0) {
			var st = new StringTokenizer(br.readLine());
			switch(st.nextToken()) {
				case "push_front" -> {
					deque.addFirst(Integer.parseInt(st.nextToken()));
				}
				case "push_back" -> {
					deque.addLast(Integer.parseInt(st.nextToken()));
				}
				case "pop_front" -> {
					if(deque.isEmpty()) sb.append("-1");
					else sb.append(deque.pollFirst());
					sb.append("\n");
				}
				case "pop_back" -> {
					if(deque.isEmpty()) sb.append("-1");
					else sb.append(deque.pollLast());
					sb.append("\n");
				}
				case "size" -> {
					sb.append(deque.size());
					sb.append("\n");
				}
				case "empty" -> {
					if(deque.isEmpty()) sb.append("1");
					else sb.append("0");
					sb.append("\n");
				}
				case "front" -> {
					if(deque.isEmpty()) sb.append("-1");
					else sb.append(deque.peekFirst());
					sb.append("\n");
				}
				case "back" -> {
					if(deque.isEmpty()) sb.append("-1");
					else sb.append(deque.peekLast());
					sb.append("\n");
				}
				default -> {
					throw new IllegalArgumentException("invalid input");
				}
			}
		}
		System.out.println(sb);
	}
}