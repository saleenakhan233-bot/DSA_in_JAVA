#include<stdio.h>
void print_8bit(int val){
    for(int i=7; i>=0; i--){
        printf("%d", (val>>i) & 1);
    }
}

int main(){
    int c[4];
    c[0] = c+60;
    c[1] = c[0] + 3;
    
}