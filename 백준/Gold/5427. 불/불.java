import java.io.*;
import java.util.*;
public class Main {
	static final int [] arx = {-1,1,0,0};
	static final int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int t = Integer.parseInt(br.readLine()); // 테스트 케이스 개수
		var sb = new StringBuilder();
		while (t-- > 0) {
			int min = Integer.MAX_VALUE;
			var st = new StringTokenizer(br.readLine());
			int m = Integer.parseInt(st.nextToken());
			int n = Integer.parseInt(st.nextToken());
			int[][] fire = new int[n][m];
			int[][] move = new int[n][m];
			Queue<int[]> fq = new LinkedList<>();
			Queue<int[]> mq = new LinkedList<>();
			for(int i = 0; i < n; i++) {
				String line = br.readLine();
				for(int j = 0; j < m; j++) {
					fire[i][j] = Integer.MAX_VALUE;
					move[i][j] = Integer.MAX_VALUE;
					char cur = line.charAt(j);
					if(cur == '.') continue;
					if(cur == '#') {
						fire[i][j] = -1;
						move[i][j] = -1;
						continue;
					}
					if(cur == '*') {
						fire[i][j] = 0;
						fq.add(new int[] {i, j});
						continue;
					}
					move[i][j] = 0;
					mq.add(new int[] {i, j});
				}
			}
			while(!fq.isEmpty()) {
				int [] cur = fq.poll();
				int x = cur[0];
				int y = cur[1];
				for(int i = 0; i < 4; i++) {
					int nx = x + arx[i];
					int ny = y + ary[i];
					if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
					if(fire[nx][ny] == -1) continue;
					if(fire[x][y] + 1 >= fire[nx][ny]) continue;
					fire[nx][ny] = fire[x][y] + 1;
					fq.add(new int[] {nx, ny});
				}
			}
			while (!mq.isEmpty()) {
				int [] cur = mq.poll();
				int x = cur[0];
				int y = cur[1];
				for(int i = 0; i < 4; i++) {
					int nx = x + arx[i];
					int ny = y + ary[i];
					if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
					if(move[nx][ny] == -1) continue;
					if(move[nx][ny] + 1 >= move[x][y]) continue;
					if(fire[nx][ny] <= move[x][y] + 1) continue;
					move[nx][ny] = move[x][y] + 1;
					mq.add(new int[] {nx, ny});
				}
			}
			for(int i = 0; i < n; i++) {
				for(int j = 0; j < m; j++) {
					if(i == 0 || i == n - 1 || j == 0 || j == m - 1) {
						if(move[i][j] == -1) continue;
						min = Math.min(min, move[i][j]);
					}
				}
			}
			if(min == Integer.MAX_VALUE) sb.append("IMPOSSIBLE");
			else sb.append(min + 1);
			sb.append("\n");
		}
		System.out.println(sb);
	}
}