package dev.breno.labs.week07;

import java.time.LocalTime;

public record TimeWindow (LocalTime start, LocalTime end){

    public TimeWindow {
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start must be earlier than the end");
        }

        if (end.isBefore(start)) {
            throw new IllegalArgumentException("End must be later than the start");
        }
    }

    public boolean overlaps(TimeWindow other){
        if(!start.isBefore(other.end) || !end.isAfter(other.start)){
            return false;
        }
        return true;
    }

}
