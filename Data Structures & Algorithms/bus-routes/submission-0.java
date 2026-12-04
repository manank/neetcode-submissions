class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        Map<Integer, List<Integer>> adjList = new HashMap<>();
        Map<Integer, Set<Integer>> routeStops = new HashMap<>();

        for (int route = 0; route < routes.length; route++) {
            routeStops.put(route, new HashSet<>());
            for (int s = 0; s < routes[route].length; s++) {
                int stop = routes[route][s];
                routeStops.get(route).add(stop);

                if (!adjList.containsKey(stop)) {
                    adjList.put(stop, new ArrayList<>());
                }

                adjList.get(stop).add(route);
            }
        }

        if (!adjList.containsKey(source)) {
            return -1;
        }

        Set<Integer> routesVisited = new HashSet<>();
        Deque<Integer> queue = new ArrayDeque<>();

        for (Integer r : adjList.get(source)) {
            routesVisited.add(r);
            queue.offer(r);
        }

        int buses = 0;

        while (!queue.isEmpty()) {
            int n = queue.size();
            buses++;
            for (int i = 0; i < n; i++) {
                int route = queue.poll();

                if (routeStops.get(route).contains(target)) {
                    return buses;
                }

                // add the connected routes.
                for (int stop : routeStops.get(route)) {
                    for (int nextRoute : adjList.get(stop)) {
                        if (!routesVisited.contains(nextRoute)) {
                            routesVisited.add(nextRoute);
                            queue.offer(nextRoute);
                        }
                    }
                }
            }
        }

        return -1;
    }
}