class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int n =bulbs.size();
        HashSet<Integer> set =  new HashSet<>();

        for(int i=0;i<n;i++){

            int bul= bulbs.get(i);

            if(set.contains(bul)){
              set.remove(bul);
            }
            else{
            set.add(bul);
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int num :set){
            list.add(num);

        }

        Collections.sort(list);

        return list;
        
    }
}