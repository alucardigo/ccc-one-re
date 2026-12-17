namespace CCC.Touch.Estimating.Services;

public interface ISettingsService
{
	void SetValue<T>(string key, T value);

	bool HasValue(string key);

	T GetValue<T>(string key, T defaultValue = default(T));

	bool TryGetValue<T>(string key, out T result);

	bool RemoveValue(string key);
}
