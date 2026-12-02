import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.stream.Collectors;


void part1(boolean min) throws IOException {
    var data = new HashMap<Integer, Integer>();

    try (var lines = Files.lines(Path.of("/workspaces/advent/2026/Day 1/input"))) {
        lines.forEach(line -> {
            var num = Integer.parseInt(line);
            data.compute(num, (k,v)->v==null? 1: v+1);
        });        
    }
;

    var topn = data.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(min ? 
            Comparator.<Integer>naturalOrder() : 
            Comparator.<Integer>reverseOrder()))
        .limit(3)
        //.collect(Collectors.toList());
        .map(x->x.getKey())
        .mapToLong(x->x)
        .reduce(1L, (a,b)->a*b);
        
    IO.println(topn);

}


void main() throws Exception {
    part1(false);
    part1(true);

}
