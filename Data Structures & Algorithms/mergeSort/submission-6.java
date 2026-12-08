// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        mergeSortHelper(0, pairs.size() - 1, pairs);
        return pairs;
    }

    private void mergeSortHelper(int s, int e, List<Pair> pairs) {
        if(e - s + 1 <= 1) {
            return;
        } 
        int m = s + (e - s ) / 2;
        mergeSortHelper(s, m, pairs);
        mergeSortHelper(m + 1, e, pairs);
        merge(s, m, e, pairs);
    }

    private void merge(int s, int m, int e, List<Pair> pairs) {
        List<Pair> left = new ArrayList<>(pairs.subList(s, m + 1));
        List<Pair> right = new ArrayList<>(pairs.subList(m + 1, e + 1));

        int i = 0; // index for left
        int j = 0; // index for right;
        int k = s; // index for pairs 

        while(i < left.size() && j < right.size()) {
            if(left.get(i).key <= right.get(j).key) {
                pairs.set(k, left.get(i));
                i++;
            }
            else {
                pairs.set(k, right.get(j));
                j++;
            }
            k++;
        }

        while(i < left.size()) {
            pairs.set(k, left.get(i));
            i++;
            k++;
        }

        while(j < right.size()) {
            pairs.set(k, right.get(j));
            j++;
            k++;
        }
    }
}
