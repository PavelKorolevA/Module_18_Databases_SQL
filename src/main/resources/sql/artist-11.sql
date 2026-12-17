SELECT a.ArtistId, COUNT(b.AlbumId) AS album_count
FROM artist a LEFT JOIN album b ON b.ArtistId = a.ArtistId
GROUP BY a.ArtistId
HAVING a.ArtistId = 11;
