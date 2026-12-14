class TimeMap {

    Map<String, TimeItem> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        TimeItem tm;

        if (map.containsKey(key)) {
            tm = map.get(key);
        } else {
            tm = new TimeItem();
        }
        tm.add(value, timestamp);
        map.put(key, tm);
    }
    
    public String get(String key, int timestamp) {
        // select the correct element using the key
        if (map.containsKey(key)) {
            TimeItem tm = map.get(key);
            return tm.search(timestamp);
        }
        return "";
    }


    class TimeItem {
        List<Integer> timestamps;
        List<String> values;

        TimeItem() {
            timestamps = new ArrayList<>();
            values = new ArrayList<>();
        }

        void add (String value, int ts) {
            timestamps.add(ts);
            values.add(value);
        }
        
        String search (int ts) {
            // binary search
            int start = 0, end = timestamps.size();
            String last = values.get(values.size() - 1), res = last;

            if (timestamps.get(0) > ts) return "";
            if (timestamps.get(timestamps.size() - 1) < ts) return last;

            while (start <= end) {
                int mid = start + (end - start) / 2;
                int midTs = timestamps.get(mid);

                if (midTs == ts) return values.get(mid);
                else if (midTs < ts) {
                    start = mid + 1;
                    res = values.get(mid);
                } else {
                    end = mid - 1;
                }
            }
            return res;
        }
    }
}
