import java.util.*;
import java.io.*;
public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new java.io.InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken()); // 물건의 개수
		int m = Integer.parseInt(st.nextToken()); // 배낭의 최대 용량
		ArrayList<int[]> items = new ArrayList<>();
		for(int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			int v = Integer.parseInt(st.nextToken()); // 부피
			int c = Integer.parseInt(st.nextToken()); // 가치
			int k = Integer.parseInt(st.nextToken()); // 개수
			int power = 1;
			while(k > 0) {
				int num = Math.min(k, power);
				items.add(new int [] {v * num, c * num});
				k -= num;
				power *= 2;
			}
		}
		int [] dp = new int [m + 1];
		for(int [] item : items) {
			for(int i = m; i >= 0; i--) {
				if(i - item[0] >= 0) {
					dp[i] = Math.max(dp[i], dp[i - item[0]] + item[1]);
				}
			}
		}
		System.out.println(dp[m]);
	}
}