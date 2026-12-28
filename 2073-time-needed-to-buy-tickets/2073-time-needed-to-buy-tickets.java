// class Solution {
//     public int timeRequiredToBuy(int[] tickets, int k) {
//         int time = 0;
//         while(tickets[k] != 0){
//             for(int i = 0 ; i < tickets.length ; i++){
//                 if(tickets[i] != 0){
//                     tickets[i]--;
//                     time++;
//                 }
//                 if(tickets[k] == 0 && i == k){
//                     return time;
//                 }
//             }
//         }
//         return time;
//     }
// }



class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < tickets.length ; i++){
            q.offer(i);
        }
        int time = 0;
        
        while(! q.isEmpty()){
            int person = q.poll();
            tickets[person]--;
            time++;

            if(tickets[person] > 0){
                q.offer(person);
            }
            if(tickets[person] == 0 && person == k){
                return time;
            }
        }
        return time;
    }
}



// Algo
// 1. create a Queue and insert indexes
// 2. initialize Time = 0 
// 3. remove person from front of Queue
// 4. decrease remaining by 1
// 5. time + by 1
// 6. Agr ticket remined h toh person ko rear me insrt karo
// 7. check whether the person is k or not , and completed tickets or not?
// 8. if yes return time

// Psuedocode




