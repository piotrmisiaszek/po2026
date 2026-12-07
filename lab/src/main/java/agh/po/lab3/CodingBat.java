    package agh.po.lab3;
    import java.util.Map;

    public class CodingBat {
        public boolean array123(int[] nums) {
            for (int i=0; i< nums.length-2; i++)
            {
                if(nums[i]==1 && nums[i+1]==2 && nums[i+2]==3) return true;
            }
            return false;
        }
        public int sum67(int[] nums) {
            boolean czysumowac=true;
            int suma=0;
            for (int i=0; i< nums.length; i++)
            {
                if(nums[i]==6) czysumowac=false;
                if(czysumowac==true) suma=suma+nums[i];
                if(nums[i]==7) czysumowac=true;

            }
            return suma;
        }

        public Map<String, String> mapAB4(Map<String, String> map) {
            if(map.containsKey("a") && map.containsKey("b")){
                String napisA = map.get("a");
                String napisB = map.get("b");

                if(napisA.length() > napisB.length()){
                    map.put("c", napisA);
                } else if(napisB.length() > napisA.length()){
                    map.put("c", napisB);
                } else {
                    map.put("a", "");
                    map.put("b", "");
                }
            }

            return map;
        }



}
