#include <iostream>
#include <vector>

using namespace std;

class Graph
{
private:
    int V;
    vector<vector<int>> adj;

public:
    Graph(int node)
    {
        V = node;
        adj.resize(node);
    }
    void addEdges(int v, int u)
    {
        adj[u].push_back(v);
        adj[v].push_back(u);
    }
    void printGraph()
    {
        for (int i = 0; i < V; i++)
        {
            cout << i << " = " << endl;
            
            for (auto x : adj[i])
                cout << x << endl;
        }
    }
};

int main()
{
    Graph x(7);
    x.addEdges(5, 6);
    x.addEdges(3, 2);
    x.printGraph();
    return 0;
}