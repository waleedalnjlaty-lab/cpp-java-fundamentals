#include <iostream>
using namespace std;

int main()
{
    // تحسين سرعة الإدخال والإخراج للمسابقة
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    int tray = 0;

    cin >> tray;
    for (int i = 1; i < tray; i++)
    {
        for (int j = 1; j <= tray - i; j++)
        {
            cout << " ";
        }
        for (int a = 1; a <= (2 * i - 1); a++)
        {
            cout << "*";
        }

        cout << endl;
    }
    return 0;
}