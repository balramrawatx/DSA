import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = 1;
        // t = fs.nextInt();
 
        while (t-- > 0) {
            int n = fs.nextInt();
            int[] groups = new int[n];
            int taxi = 0;
            int c1 =0, c2 =0, c3 = 0, c4=0;
            for(int i =0; i<n; i++){
                groups[i]= fs.nextInt();
                int a = groups[i];
                if(a==1) c1++;
                else if(a==2) c2++;
                else if(a==3) c3++;
                else if(a==4) c4++;
            }
            
            taxi += c4;
            
            taxi += c3;
            c1 = Math.max(0,c1-c3);
            
            taxi += c2/2;
            if(c2%2!= 0){
                taxi++;
                c1 = Math.max(0, c1-2);
            }
            
            taxi += c1/4;
            
            if(c1%4 != 0){
                taxi++;
            }
            
            out.println(taxi);
            
            
}
 
out.flush();
}
 
static class FastScanner {
    private final BufferedReader br;
    private StringTokenizer st;
 
    FastScanner(InputStream in) {
        br = new BufferedReader(new InputStreamReader(in));
    }
 
String next() throws IOException {
    while (st == null || !st.hasMoreTokens()) {
        String line = br.readLine();
        if (line == null) return null;
        st = new StringTokenizer(line);
    }
return st.nextToken();
}
 
int nextInt() throws IOException {
    return Integer.parseInt(next());
}
 
long nextLong() throws IOException {
    return Long.parseLong(next());
}
}
}