package com.caiocesarmods.caioclimates.Seasons;

import net.minecraft.util.math.ChunkPos;

import java.util.ArrayDeque;
import java.util.Queue;

public class SeasonChunkQueue {
    private static final Queue<ChunkPos> QUEUE = new ArrayDeque<>();

    public static void add(ChunkPos pos) {
        QUEUE.add(pos);
    }

    public static ChunkPos poll() {
        return QUEUE.poll();
    }

    public static boolean isEmpty() {
        return QUEUE.isEmpty();
    }
}
