enum Colors {
    r(0),
    o(1),
    y(2),
    g(3),
    b(4),
    v(5);

    final int val;
    Colors(int val) {
        this.val = val;
    }
}

int dist_to_next(Colors c, Colors n) {
    var nv = n.val;
    if (c.val >= nv) nv += 6;
    return nv-c.val;
    
}

void main(String argv[]) throws Exception {
    String input;
    if (argv.length == 0) {
        input = Files.readString(Path.of("/workspaces/advent/2026/Day 2/input"));
    } else {
        input = argv[0];
    }

    //simple(input);
    maximised(input);
}

void maximised(String input) {    
    var data = input.chars()
        .mapToObj(x->Colors.valueOf(Character.toString(x)))
        .collect(Collectors.groupingBy(x->x, Collectors.counting()));
        
    
    
}

void simple(String input) {
    int distance = 0;
    Colors current = Colors.r;

    for(char x : input.toCharArray()) {
        Colors next = Colors.valueOf(String.valueOf(x));
        distance += dist_to_next(current, next);
        current = next;
    }

    IO.println(distance);

}