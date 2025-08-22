#include <bits/stdc++.h>
using namespace std;

int main() {
	ios::sync_with_stdio(false);
	cin.tie(nullptr);

	int t; 
	if (!(cin >> t)) return 0;
	while (t--) {
		int n; cin >> n;
		vector<long long> a(n);
		for (int i = 0; i < n; ++i) cin >> a[i];
		sort(a.begin(), a.end());

		bool ok = true;
		long long slack_sum = 0; // S = sum_{i=1..n} (i - b_i)
		for (int i = 0; i < n; ++i) {
			long long limit = i + 1; // position i corresponds to k = i+1
			if (a[i] > limit) { ok = false; break; }
			slack_sum += (limit - a[i]);
		}

		if (!ok) {
			cout << "Second\n";
			continue;
		}
		cout << (slack_sum % 2 == 1 ? "First\n" : "Second\n");
	}
	return 0;
}