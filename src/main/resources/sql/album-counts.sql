SELECT a.ArtistId, a.Name, COUNT(b.AlbumId) AS album_count
FROM artist a LEFT JOIN album b ON b.ArtistId = a.ArtistId
GROUP BY a.ArtistId, a.Name
ORDER BY a.ArtistId;
