import java.util.*;
public class phonenumber {
    public static void solve(String digits , int index , StringBuilder output , List<String> ans, String[]mapping){
        // base case 
        if(index>= digits.length()){
            ans.add(output.toString());
            return ;
        }
        int value = digits.charAt(index) - '0';
        String mappedString = mapping[value];
        for(int i = 0 ; i< mappedString.length() ; i++){
            output.append(mappedString.charAt(i));
            solve(digits, index+1 , output , ans, mapping);
            output.deleteCharAt(output.length()-1);

        }

       
    }
    public List<String> combinations(String digits){
        String[] mapping =  {"" , "" , "abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> ans = new ArrayList<>();
        int index = 0 ; 
        StringBuilder output = new StringBuilder();
        solve(digits, index , output ,ans,mapping);
        return ans ;

    }
    public static void main(String[] args){
        phonenumber obj = new phonenumber();
        String digits = "23";
        List<String> ans = obj.combinations(digits);
        System.out.println(ans);
    }
   
    
}
