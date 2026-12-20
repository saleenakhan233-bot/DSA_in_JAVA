#include <iostream>
#include <climits>
using namespace std;

int main(){
    int arr[] = {8,4,1,-3,6,5};
    int n = sizeof(arr) / sizeof(arr[0]);

    for(int i = 0; i < n - 1; i++){
      
    int min = INT32_MAX;
    int mindx = -1;

    for(int j=i; j<n; j++){
        if(arr[j]<min){
            min = arr[j];
            mindx = j;
        }
    }

    int temp = arr[i];
    arr[i] = arr[mindx];
    arr[mindx] = temp;

    }

    for(int i=0; i<n; i++){
        cout<<arr[i]<<" ";
    }
}