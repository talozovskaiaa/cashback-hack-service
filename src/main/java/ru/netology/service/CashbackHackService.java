package ru.netology.service;

public class CashbackHackService {
    private final int boundary = 1000;

    public int remain(int amount) {
        if (amount == 0) {
            return boundary;
        }
        if (amount % boundary == 0) {
            return 0;
        }
        if (amount < 0) {
            return amount;
        }
        return boundary - (amount % boundary);
    }
}