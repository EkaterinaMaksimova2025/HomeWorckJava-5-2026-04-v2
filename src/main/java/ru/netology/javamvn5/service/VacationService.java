package ru.netology.javamvn5.service;

public class VacationService {

    public int calculate(int income, int expenses, int threshold){
        int money = 0;
        int vacations = 0;
        for (int i = 0; i < 12; i++){
            if (money >= threshold){
                vacations ++;
                money -= expenses;
                money /= 3;
            }
            else{
                money += income - expenses;
            }
        }
        return vacations;


    }
}