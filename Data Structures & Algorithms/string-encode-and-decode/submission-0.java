class Solution {

    public String encode(List<String> strs) {

       StringBuilder sb = new StringBuilder(); 

       for(int i=0;i<strs.size();i++) {
         String temp = strs.get(i);
         sb.append(temp.length());
         sb.append("#");
         sb.append(temp); 
       }

       return sb.toString();

    }

    List<String> result = new ArrayList<>();

    public List<String> decode(String str) {
        int i = 0;

        while(i<str.length()) {

            int j=i;

            while(str.charAt(j) != '#')
            {
                j++;
            }

            int length = Integer.parseInt(str.substring(i,j));
            int start = j+1;
            int end = start+length;
            result.add(str.substring(start,end));
            i = end;

       }
       return result;



        // int i=0,j=0;

        // while(j<=str.length()-1)   //4#kush
        // {
        //     j = i+1+str.charAt(i);
        //     String s = str.substring(i+2,j);
        //     result.add(s);  
        //     i = j+1; 

        // }

        // return result;
    }
}
