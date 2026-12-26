class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        Collections.sort(bulbs);
        List<Integer> list = new ArrayList<>();
        int st = 0;
        int nxt = 0;

        int count = 0;
        while(nxt<n){
            if (bulbs.get(st).equals(bulbs.get(nxt))) {

                count++;
                nxt++;
            } else {
                if (count % 2 != 0) {
                    list.add(bulbs.get(st));
                }
                st = nxt;
                count = 0;

            }
        }
        if(count%2!=0){
            list.add(bulbs.get(st));
        }
        return list;

    }
}