import java.util.*;

class Solution {
    
    static boolean[] visited;
    
    public int solution(int n, int[][] computers) {
        
        List<Node> nodes = new ArrayList<>();
        
        visited = new boolean[n];
        
        for (int i=0; i<n; i++) {
            nodes.add(new Node(i));
        }
        
        for (int i=0; i<n; i++) {
            int[] t = computers[i];
            Node node = nodes.get(i);
            for (int j=0; j<t.length; j++) {
                if (i==j) {
                    continue;
                }
                if (computers[i][j] == 1) {
                    node.add(j);
                }
            }
        }
        
        // dfs 돈 횟수를 세야하는데 흠...
        
        int cnt = 0;
        for (int i=0; i<n; i++) {
            if (!visited[i]) {
                System.out.println("node" + i + " dfs 시작");
                dfs(nodes.get(i), nodes);
                cnt++;
            }
        }
        return cnt;

        // 예상 탐험 횟수: 1 -> 2 dfs 종료  
    }
    
    public void dfs(Node targetNode, List<Node> nodes) {
        if (visited[targetNode.value]) {
            return;
        }
        
        visited[targetNode.value] = true;
        System.out.println("방문 노드 : " + targetNode.value);
        
        for (int c : targetNode.connected) {
            if (visited[nodes.get(c).value]) {
                continue;
            }
            dfs(nodes.get(c), nodes);
        }
    }
}


class Node {
    int value;
    List<Integer> connected = new ArrayList<>();
    
    public Node(int value) {
        this.value = value;
    }
    
    public void add(int targetNode) {
        connected.add(targetNode);
    }
    
    public void print() {
        System.out.println(connected.toString());
    }
    
}