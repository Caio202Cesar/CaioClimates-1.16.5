package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.event.PendingChunk;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class SeasonChunkQueue {

    private static final LinkedHashSet<PendingChunk> QUEUE = new LinkedHashSet<>();

    public static void add(PendingChunk pos) {
        QUEUE.add(pos);
    }

    public static PendingChunk poll() {

        Iterator<PendingChunk> iterator = QUEUE.iterator();

        if (!iterator.hasNext()) {
            return null;
        }

        PendingChunk pos = iterator.next();
        iterator.remove();

        return pos;
    }

    public static boolean isEmpty() {
        return QUEUE.isEmpty();
    }

    public static int size() {
        return QUEUE.size();
    }
}
