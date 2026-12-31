in Simple terms comparator can be explained as that it is used to write our own logic for sorting done using collections.sort() here is the example code which successfully rund the following 

  import java.util.*;

class Main{
    public static void main(String args[]){
      
    
        Comparator<Integer> cm=new Comparator<Integer>(){
            
            public int compare(Integer i,Integer j){
            
            if(i%10>j%10){
                return 1;
            }
            else{
                return -1;
            }
            }
        };
        
          List<Integer> l=new ArrayList<>();
        
        l.add(39);
        l.add(138);
        l.add(17);
        l.add(41);
        l.add(6);
        l.add(1);
        
        Collections.sort(l,cm);
        
        System.out.print(l);
    }
}
