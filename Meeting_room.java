import java.util.*;

public class Meeting_room {
    public static void main(String[] args) {
        int start[]={1, 10, 7};
        int end[]={4, 15, 10};
        System.out.print(meetingroom(start,end));

    }
    public static int meetingroom(int start[], int end[]){
        int time[][]=new int[start.length][2];
        for(int i=0;i<start.length;i++){
            time[i][0]=start[i];
            time[i][1]=end[i];
        }
        Arrays.sort(time, (a,b)->Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(time[0][1]);
        for(int i=1;i<start.length;i++){
            if(time[i][0]>=pq.peek()){
                pq.poll();
            }
            pq.add(time[i][1]);
        }
        return pq.size();
    }
}
