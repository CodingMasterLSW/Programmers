import java.util.*;


// ICN -> ATL -> INC -> SFO -> ATL -> SFO


// 마지막 방문 시점에만 result에 넣어준다? 
// 재귀 1) 
    // INC -> ATL
           // ATL -> INC
    // INC -> SFO

// result 처리 안 하면 나와야하는 코드: INC -> ALT -> SFO -> ATL


class Solution {
    
    static Map<String, Node> nodes = new HashMap<>();
    static List<String> result = new ArrayList<>();
    static int ticketCount;
    
    public String[] solution(String[][] tickets) {
        ticketCount = tickets.length;
        
        for (int i=0; i<tickets.length; i++) {
            String[] v = tickets[i];
            String dep = v[0];
            String arr = v[1];
            
            if (nodes.get(dep) == null) {
                nodes.put(dep, new Node(dep));
            }
            
            if (nodes.get(arr) == null) {
                nodes.put(arr, new Node(arr));
            }
            
            nodes.get(dep).add(arr);
        }
        
        result.add("ICN");
        dfs("ICN");
        
        String[] answer = new String[result.size()];        
        for (int i=0; i<result.size(); i++) {
            answer[i] = result.get(i);
        }
        
        return answer;
    }
    
    public boolean dfs(String target) {
        if (result.size() == ticketCount+1) {
            return true;
        }
        
        Node node = nodes.get(target); // ALT
        List<String> arr = node.connected; // INC
        
        for (int i=0; i<arr.size(); i++) {
            String c = arr.get(i);
            arr.remove(c);
            result.add(c);
            
            if (dfs(c)) {
                return true;
            }
            
            result.remove(result.size() - 1);
            arr.add(i, c);
        }   
        return false;
    }
}

class Node {
    
    String name;
    List<String> connected = new ArrayList<>();
    
    public Node(String name) {
        this.name = name;
    }
    
    public void add(String name) {
        connected.add(name);
        Collections.sort(connected);
    }
    
    public void remove(String target) {
        connected.remove(target);
    }
}

// 티켓 개수를 저장해놓자... 하 그럼 개복잡한데
