public class removeoccuranceofsubstring{
    public static String solution(String s , String part){
        while(s.contains(part)){
            int index = s.indexOf(part);
            s = s.substring(0,index) + s.substring(index+part.length());
        }
        return s.toString();
    }
    public static void main(String args[]){
        String s = "daabcbaabcbc";
        String part = "abc";
        System.out.print(solution(s,part));
    }
}