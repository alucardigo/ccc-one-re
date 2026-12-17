using System;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework.Serialization;
using CCC.Touch.Framework.Threading;
using CCC.Touch.Framework.Windows.Cryptography;
using CCC.Touch.Framework.Windows.Storage;
using Newtonsoft.Json;
using Windows.Storage;

namespace CCC.Touch.Estimating.Services.Workfile.AutoSave;

public sealed class AutoSaveStorageProxy
{
	private const string EncryptionKey = "@u105av3";

	private const string AutoSaveFolderName = "AutoSave";

	private const string AutoSaveFileName = "autosave.bin";

	private const string AutoSaveMetaFileName = "autosave-meta.bin";

	private readonly int _userId;

	private readonly AsyncLock _asyncLock = new AsyncLock();

	public AutoSaveStorageProxy(int userId)
	{
		_userId = userId;
	}

	private async Task<StorageFolder> getDirectoryAsync()
	{
		return await (await ApplicationData.Current.LocalFolder.CreateFolderAsync("AutoSave", (CreationCollisionOption)3).AsTask<StorageFolder>()).GetOrCreateFolderAsync(_userId.ToString());
	}

	public Task UpsertAsync(WorkfileDocumentMetadata meta, WorkfileDocument document)
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("UpsertAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\AutoSaveStorageProxy.cs", 42))
			{
				string metaJson = default;
				_ = metaJson;
				metaJson = await CCC.Touch.Framework.Serialization.JsonSerializer.SerializeAsync(meta);
				string documentJson = default;
				_ = documentJson;
				documentJson = await CCC.Touch.Framework.Serialization.JsonSerializer.SerializeAsync(document);
				StorageFolder folder = default;
				_ = folder;
				folder = await getDirectoryAsync();
				IStorageFile metaFile = null;
				IStorageFile autoSaveFile = null;
				await FileOperationHelper.ExecuteWithRetryAsync(async () =>
				{
					_ = metaFile;
					metaFile = (IStorageFile)(object)(await folder.CreateFileAsync("autosave-meta.bin", (CreationCollisionOption)3).AsTask<StorageFile>());
					_ = autoSaveFile;
					autoSaveFile = (IStorageFile)(object)(await folder.CreateFileAsync("autosave.bin", (CreationCollisionOption)3).AsTask<StorageFile>());
				});
				await FileOperationHelper.ExecuteWithRetryAsync(async () =>
				{
					await FileIO.WriteTextAsync(autoSaveFile, CryptoUtility.Encryption(documentJson, "@u105av3", _userId.ToString())).AsTask();
				});
				await FileOperationHelper.ExecuteWithRetryAsync(async () =>
				{
					await FileIO.WriteTextAsync(metaFile, CryptoUtility.Encryption(metaJson, "@u105av3", _userId.ToString())).AsTask();
				});
			}
		});
	}

	public Task DeleteAsync()
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("DeleteAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\AutoSaveStorageProxy.cs", 74))
			{
				StorageFolder folder = await getDirectoryAsync();
				StorageFile metaFile = await folder.CreateFileAsync("autosave-meta.bin", (CreationCollisionOption)3).AsTask<StorageFile>();
				StorageFile autoSaveFile = await folder.CreateFileAsync("autosave.bin", (CreationCollisionOption)3).AsTask<StorageFile>();
				await metaFile.DeleteAsync().AsTask();
				await autoSaveFile.DeleteAsync().AsTask();
			}
		});
	}

	public Task<WorkfileDocumentMetadata> GetMetaDocumentAsync()
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("GetMetaDocumentAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\AutoSaveStorageProxy.cs", 98))
			{
				StorageFolder folder = await getDirectoryAsync();
				if (!(await folder.ContainsFileAsync("autosave-meta.bin")))
				{
					return (WorkfileDocumentMetadata)null;
				}
				return await CCC.Touch.Framework.Serialization.JsonSerializer.DeserializeAsync<WorkfileDocumentMetadata>(CryptoUtility.Decryption(await FileIO.ReadTextAsync((IStorageFile)(object)(await folder.CreateFileAsync("autosave-meta.bin", (CreationCollisionOption)3).AsTask<StorageFile>())).AsTask<string>(), "@u105av3", _userId.ToString()), new JsonConverter[1]
				{
					new AutoSaveEventJsonConverter()
				});
			}
		});
	}

	public Task<WorkfileDocument> GetaDocumentAsync()
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("GetaDocumentAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\AutoSaveStorageProxy.cs", 119))
			{
				StorageFolder folder = await getDirectoryAsync();
				if (!(await folder.ContainsFileAsync("autosave.bin")))
				{
					return (WorkfileDocument)null;
				}
				return await CCC.Touch.Framework.Serialization.JsonSerializer.DeserializeAsync<WorkfileDocument>(CryptoUtility.Decryption(await FileIO.ReadTextAsync((IStorageFile)(object)(await folder.CreateFileAsync("autosave.bin", (CreationCollisionOption)3).AsTask<StorageFile>())).AsTask<string>(), "@u105av3", _userId.ToString()), new JsonConverter[0]);
			}
		});
	}
}
